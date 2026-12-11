package org.springaicommunity.session.redis;

import org.jspecify.annotations.Nullable;
import org.springframework.ai.session.EventFilter;
import org.springframework.ai.session.Session;
import org.springframework.ai.session.SessionEvent;
import org.springframework.ai.session.SessionRepository;

import java.time.Instant;
import java.util.List;

public final class RedisSessionRepository implements SessionRepository {

	private RedisSessionRepository() {

	}

	@Override
	public Session save(Session session) {
		return null;
	}

	@Override
	public boolean saveIfAbsent(Session session) {
		return false;
	}

	@Override
	public @Nullable Session findById(String sessionId) {
		return null;
	}

	@Override
	public List<Session> findByMetadata(String name, String value) {
		return List.of();
	}

	@Override
	public void delete(String sessionId) {

	}

	@Override
	public int deleteExpiredSessions(Instant before) {
		return 0;
	}

	@Override
	public void appendEvent(SessionEvent event) {

	}

	@Override
	public boolean appendEvents(String sessionId, List<SessionEvent> events, long expectedVersion) {
		return false;
	}

	@Override
	public long getEventVersion(String sessionId) {
		return 0;
	}

	@Override
	public List<SessionEvent> findEvents(String sessionId, EventFilter filter) {
		return List.of();
	}

}
