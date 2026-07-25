package com.sonymusic.app.domain.usecase

abstract class BaseUseCase<in P, out R> {
    abstract suspend fun execute(params: P): R
}
