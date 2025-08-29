package com.adm.movieapp.data.remote

import com.adm.movieapp.data.remote.dto.MovieDetailDto
import com.adm.movieapp.data.remote.dto.MoviesDto
import com.adm.movieapp.util.Constants.API_KEY
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieAPI {

    // http://www.omdbapi.com/?s=batman&apikey=29628ff5
    // http://www.omdbapi.com/?i=tt0372784&apikey=29628ff5

    @GET(".")

    suspend fun getMovies(
        @Query("s") searchString: String,
        @Query("apikey") apiKey: String = API_KEY
    ): MoviesDto

    @GET(".")
    suspend fun getMovieDetail(
        @Query("i") imdbId: String,
        @Query("apikey") apiKey: String = API_KEY
    ) : MovieDetailDto
}