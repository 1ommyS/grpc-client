package ru.itpark.lessons.storage.prices.presentation

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.itpark.lessons.storage.catalog.categories.presentation.grpc.GrpcClient

@RestController
@RequestMapping("/")
class TestController(
    private val grpcClient: GrpcClient,
) {
    @GetMapping
    fun sendGrpcRequest() = grpcClient.sendGrpcRequest()
}
