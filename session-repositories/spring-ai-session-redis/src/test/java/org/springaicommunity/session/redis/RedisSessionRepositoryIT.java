package org.springaicommunity.session.redis;

import org.springframework.ai.session.SessionRepository;
import org.springframework.ai.test.session.AbstractSessionRepositoryContractTests;

class RedisSessionRepositoryIT extends AbstractSessionRepositoryContractTests {

	@Override
	protected SessionRepository createRepository() {
		return RedisSessionRepository.builder().connectionFactory(RedisSessionTestSupport.connectionFactory()).build();
	}

}
