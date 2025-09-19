package com.nike.nike.demo.controller

import com.nike.nike.demo.dto.NikeRequest
import com.nike.nike.demo.dto.NikeResponse
import com.nike.nike.demo.service.NikeService
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

import mu.KotlinLogging
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody

@RestController
@RequestMapping("v1/nike")
class NikeController(
        private val service: NikeService
) {

    companion object {
        private val logger = KotlinLogging.logger {}
    }

    @PostMapping("")
    fun testController(@RequestBody request: NikeRequest) : NikeResponse?  {
        logger.info { "request info : $request" }
        return service.test(request)
    }

}