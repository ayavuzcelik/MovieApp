package com.adm.movieapp.domain.use_case.get_movies

import coil.network.HttpException
import com.adm.movieapp.data.remote.dto.toMoveList
import com.adm.movieapp.domain.model.Movie
import com.adm.movieapp.domain.repository.MovieRepository
import com.adm.movieapp.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOError
import javax.inject.Inject

class GetMoviesUseCase @Inject constructor(private val repository: MovieRepository){
    fun executeGetMovies(search : String) : Flow<Resource<List<Movie>>> = flow {
       try {
              emit(Resource.Loading())
              val movies = repository.getMovies(search)
              if(movies.Response.equals("True")){
                    emit(Resource.Success(data = movies.toMoveList()))
              }else{
                    emit(Resource.Error(message = "No movies found"))
              }
       }catch (e: IOError){
              emit(Resource.Error(message = e.message ?: "An unexpected error occured"))
       } catch (e: HttpException){
                emit(Resource.Error(message = e.localizedMessage ?: "An unexpected error occured"))
       }
    }
}