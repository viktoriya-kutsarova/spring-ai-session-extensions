package org.springaicommunity.session.redis;

import java.time.Instant;
import java.util.List;

import org.jspecify.annotations.Nullable;

import org.springframework.ai.session.EventFilter;
import org.springframework.ai.session.Session;
import org.springframework.ai.session.SessionEvent;
import org.springframework.ai.session.SessionRepository;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.Assert;

public final class RedisSessionRepository implements SessionRepository {

	private final StringRedisTemplate redisTemplate;

	private RedisSessionRepository(RedisConnectionFactory redisConnectionFactory) {
		this.redisTemplate = new StringRedisTemplate(redisConnectionFactory);
	}

	/**
	 * Returns a new {@link Builder}
	 * @return the builder
	 */
	public static Builder builder() {
		return new Builder();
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

	public static final class Builder {

		private @Nullable RedisConnectionFactory redisConnectionFactory;

		private Builder() {
		}

		/**
		 * The connection to Redis: standalone or cluster, through Lettuce or Jedis.
		 * @param redisConnectionFactory the connection factory
		 * @return this builder
		 */
		public Builder connectionFactory(RedisConnectionFactory redisConnectionFactory) {
			Assert.notNull(redisConnectionFactory, "redisConnectionFactory must not be null");
			this.redisConnectionFactory = redisConnectionFactory;
			return this;
		}

		/**
		 * Builds the Redis Session Repository
		 * @return the repository
		 */
		public RedisSessionRepository build() {
			RedisConnectionFactory redisConnectionFactory = this.redisConnectionFactory;
			Assert.state(redisConnectionFactory != null, "redisConnectionFactory must be set");
			return new RedisSessionRepository(redisConnectionFactory);
		}

	}

}
