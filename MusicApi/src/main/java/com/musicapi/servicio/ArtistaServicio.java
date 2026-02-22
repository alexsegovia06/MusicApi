package com.musicapi.servicio;

import com.musicapi.model.Artista;
import com.musicapi.repositorio.ArtistaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistaServicio {

    private final ArtistaRepositorio artistaRepositorio;

    //inyeccion de dependencias
    public ArtistaServicio(ArtistaRepositorio artistaRepositorio) {
        this.artistaRepositorio = artistaRepositorio;
    }

    public List<Artista> buscarTodos(){
        return artistaRepositorio.buscarTodos();
    }

    public Artista getArtista(Long id) {
        return artistaRepositorio.getArtista(id);
    }

    public Artista postArtista(Artista artista) {
        return artistaRepositorio.postArtista(artista);
    }

    public boolean deleteArtista(Long id) {
        return artistaRepositorio.deleteArtista(id);
    }

    public Artista actualizarArtista(Long id, Artista artista) {
        return artistaRepositorio.actualizarArtista(id, artista);
    }

}
