package com.nike.nike.demo.service

import com.nike.nike.demo.dto.NikeRequest
import com.nike.nike.demo.dto.NikeResponse
import mu.KotlinLogging
import org.springframework.stereotype.Service

@Service
class NikeService() {
    companion object {
        private val logger = KotlinLogging.logger {}
    }


    fun test(request: NikeRequest) : NikeResponse? {
        logger.info { "input request : $request" }
        return NikeResponse("Hello From Nike")
    }

}