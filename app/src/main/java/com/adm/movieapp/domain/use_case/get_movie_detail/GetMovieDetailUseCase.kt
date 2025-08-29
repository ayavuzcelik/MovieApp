package com.adm.movieapp.domain.use_case.get_movie_detail

import coil.network.HttpException
import com.adm.movieapp.data.remote.dto.toMoveList
import com.adm.movieapp.data.remote.dto.toMovieDetail
import com.adm.movieapp.domain.model.Movie
import com.adm.movieapp.domain.model.MovieDetail
import com.adm.movieapp.domain.repository.MovieRepository
import com.adm.movieapp.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOError
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(private val repository: MovieRepository) {
    fun executeGetMovies(imdbId : String) : Flow<Resource<MovieDetail>> = flow {
        try {
            emit(Resource.Loading())
            val movieDetail = repository.getMovieDetails(imdbId)
            emit(Resource.Success(movieDetail.toMovieDetail()))

        }catch (e: IOError){
            emit(Resource.Error(message = e.message ?: "An unexpected error occured"))
        } catch (e: HttpException){
            emit(Resource.Error(message = e.localizedMessage ?: "An unexpected error occured"))
        }
    }
}