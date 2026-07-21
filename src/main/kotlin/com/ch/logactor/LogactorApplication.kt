package com.ch.logactor

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class LogactorApplication

fun main(args: Array<String>) {
	runApplication<LogactorApplication>(*args)
}
