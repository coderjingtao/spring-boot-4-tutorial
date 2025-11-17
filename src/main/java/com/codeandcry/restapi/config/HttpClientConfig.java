package com.codeandcry.restapi.config;

import com.codeandcry.restapi.todos.TodoService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration(proxyBeanMethods = false)
@ImportHttpServices(TodoService.class)
public class HttpClientConfig {

//    @Bean
//    public TodoService todoService(RestClient.Builder restClientBuilder) {
//        RestClient restClient = restClientBuilder.baseUrl("https://jsonplaceholder.typicode.com").build();
//        RestClientAdapter restClientAdapter = RestClientAdapter.create(restClient);
//        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(restClientAdapter).build();
//        return factory.createClient(TodoService.class);
//    }
}
