package org.springaicommunity.session.redis;

import org.junit.jupiter.params.shadow.de.siegmar.fastcsv.util.Nullable;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.utility.DockerImageName;

import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;

final class RedisSessionTestSupport {

	private static final GenericContainer<?> REDIS_CONTAINER = new GenericContainer<>(
			DockerImageName.parse("redis:8.4-alpine"))
		.withExposedPorts(6379);

	private static @Nullable LettuceConnectionFactory lettuceConnectionFactory;

	private RedisSessionTestSupport() {
	}

	static LettuceConnectionFactory connectionFactory() {
		LettuceConnectionFactory factory = lettuceConnectionFactory;
		if (factory != null) {
			return factory;
		}
		REDIS_CONTAINER.start();
		factory = new LettuceConnectionFactory(
				new RedisStandaloneConfiguration(REDIS_CONTAINER.getHost(), REDIS_CONTAINER.getMappedPort(6379)));
		factory.start();
		lettuceConnectionFactory = factory;
		return factory;
	}

}
