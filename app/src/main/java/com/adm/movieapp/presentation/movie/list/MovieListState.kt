package com.adm.movieapp.presentation.movie.list

import com.adm.movieapp.domain.model.Movie

data class MovieListState(
    val isLoading : Boolean = false,
    val movies : List<Movie> = emptyList(),
    val error : String = "",
    val search: String = "batman"
)