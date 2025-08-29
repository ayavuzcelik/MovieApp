package com.adm.movieapp.domain.repository

import com.adm.movieapp.data.remote.dto.MovieDetailDto
import com.adm.movieapp.data.remote.dto.MoviesDto

interface MovieRepository {
    suspend fun getMovies(search : String): MoviesDto
    suspend fun getMovieDetails(imdbID: String): MovieDetailDto
}