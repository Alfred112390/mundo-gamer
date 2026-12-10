package co.mundogamer.catalog.infrastructure;

import co.mundogamer.catalog.application.CatalogService;
import co.mundogamer.catalog.application.port.in.QueryCatalog;
import co.mundogamer.catalog.application.port.out.GameCatalog;
import co.mundogamer.catalog.infrastructure.persistence.EmptyGameCatalog;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration(proxyBeanMethods = false)
class CatalogConfiguration {

    @Bean
    @Profile("!postgresql & (dev | test)")
    GameCatalog gameCatalog() {
        return new EmptyGameCatalog();
    }

    @Bean
    QueryCatalog queryCatalog(GameCatalog gameCatalog) {
        return new CatalogService(gameCatalog);
    }
}
