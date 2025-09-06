package ru.itpark.lessons.storage.catalog.categories.presentation.grpc

import net.devh.boot.grpc.client.inject.GrpcClient
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.stereotype.Service
import ru.itpark.lessons.storage.generated.proto.categories.CategoryServiceGrpc
import ru.itpark.lessons.storage.generated.proto.categories.GetCategoriesRequest
import ru.itpark.lessons.storage.generated.proto.categories.GetCategoriesResponse

@Configuration
class GrpcClients {
    @GrpcClient("category-service")
    private lateinit var client: CategoryServiceGrpc.CategoryServiceBlockingStub

    @Bean
    fun categoryGrpcClient(): CategoryServiceGrpc.CategoryServiceBlockingStub = client
}

data class Categories(
    var id: String,
    var title: String,
    var description: String,
    var imageUrl: String,
)

@Service
class GrpcClient(
    val client: CategoryServiceGrpc.CategoryServiceBlockingStub,
) {
    private val log = LoggerFactory.getLogger(GrpcClient::class.java)

    fun sendGrpcRequest(): List<Categories> {
        val categories: GetCategoriesResponse =
            client.getCategories(
                GetCategoriesRequest
                    .newBuilder()
                    .setCategoryId("pup")
                    .build(),
            )

        categories.categoriesList.forEach {
            if (!it.hasImageUrl()) {
                log.error("Не проставлена картинка категории для категории с айди ${it.categoryId}")
            }
        }

        return categories.categoriesList.map {
            Categories(
                id = it.categoryId,
                title = it.title,
                description = it.description,
                imageUrl = it.imageUrl,
            )
        }
    }
}
