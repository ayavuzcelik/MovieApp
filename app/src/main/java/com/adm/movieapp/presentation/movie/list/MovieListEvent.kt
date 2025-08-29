package com.adm.movieapp.presentation.movie.list

sealed class MovieListEvent {
    data class Search(val search: String) : MovieListEvent()
}