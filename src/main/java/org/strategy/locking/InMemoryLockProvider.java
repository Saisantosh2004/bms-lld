package org.strategy.locking;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;

public class InMemoryLockProvider implements LockProvider {
	private static class Expiry{
		public long deadline;
		public String userId;
		public Expiry(long expirtTime, String userId) {
			this.deadline = expirtTime;
			this.userId = userId;
		}
	}

	public ConcurrentHashMap<String, Expiry> locks = new ConcurrentHashMap<>();

	@Override
	public boolean tryLock(String key, String userId, long ttlMs) {
		long now =  System.currentTimeMillis();
		Expiry expiry = new Expiry(now + ttlMs, userId);
		return locks.compute(key, (k, v) -> (v == null) || ( v.deadline <= now) ? expiry : v) == expiry;
	}

	@Override
	public void unlock(String key) {
		locks.remove(key);
	}

	@Override
	public boolean isLockExpired(String key) {
		Expiry expiry = locks.get(key);
		if (expiry == null) {
			return false;
		}
		return expiry.deadline - System.currentTimeMillis() < 0;
	}

	@Override
	public boolean isLockedBy(String key, String userId) {
		return locks.get(key).userId.equalsIgnoreCase(userId);
	}
}
