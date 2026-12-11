/*
 * Copyright 2002-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.graphql.server.webflux;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import org.springframework.graphql.server.WebSocketHandlerTestSupport;
import org.springframework.http.codec.ServerCodecConfigurer;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.cors.reactive.CorsConfigurationSource;
import org.springframework.web.cors.reactive.DefaultCorsProcessor;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Origin checks of {@link GraphQlWebSocketHandler} through constructors that
 * exist before {@code CorsConfiguration} support.
 */
class GraphQlWebSocketHandlerOriginTests extends WebSocketHandlerTestSupport {

	@Test
	void crossOriginHandshakeIsRefusedByDefault() {
		Object handler = new GraphQlWebSocketHandler(initHandler(), ServerCodecConfigurer.create(), Duration.ofSeconds(60));
		assertThat(handler).isInstanceOf(CorsConfigurationSource.class);

		MockServerWebExchange exchange = MockServerWebExchange.from(MockServerHttpRequest.get("https://spring.io/graphql")
				.header("Origin", "https://example.org"));
		CorsConfigurationSource source = (CorsConfigurationSource) handler;
		assertThat(new DefaultCorsProcessor().process(source.getCorsConfiguration(exchange), exchange)).isFalse();
	}

}
