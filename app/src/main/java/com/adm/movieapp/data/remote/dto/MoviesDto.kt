package com.adm.movieapp.data.remote.dto

import com.adm.movieapp.domain.model.Movie

data class MoviesDto(
    val Response: String,
    val Search: List<Search>,
    val totalResults: String
)

fun MoviesDto.toMoveList(): List<Movie> {
    return Search.map {
        it -> Movie(
            Poster = it.Poster,
            Title = it.Title,
            Year = it.Year,
            imdbID = it.imdbID
        )
    }
}