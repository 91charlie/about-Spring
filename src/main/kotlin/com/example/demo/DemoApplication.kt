package com.example.demo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DemoApplication

fun main(args: Array<String>) {
	runApplication<DemoApplication>(*args)
}

// 컨피규레이션
// bean
// 코드 - 빈

// b <- a
// b(a)

// 빈을 생성 -> 스프링컨테이너에 포함 -> @componentScan

