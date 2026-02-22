package com.musicapi.repositorio;

import com.musicapi.model.Artista;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ArtistaRepositorio {

    //iniciar lista vacia
    private final List<Artista> artistas = new ArrayList<>();

    //crear el id a partir de 1
    private Long artistaId = 1L;

    public List<Artista> buscarTodos() {
        return artistas;
    }

    //buscar al artista con un ciclo y devolverlo si esta, si no se devuelve null
    public Artista getArtista(Long id) {
        for(Artista artista : artistas) {
            if(artista.getArtistaId().equals(id)) {
                return artista;
            }
        }
        return null;
    }

    //para crear al artista se suma 1 al id para que sea unico y se anade a la lista
    public Artista postArtista(Artista artista) {
        artista.setArtistaId(artistaId++);
        artistas.add(artista);
        return artista;
    }

    //borrar un artista
    public boolean deleteArtista(Long id) {
        return artistas.removeIf(artista -> artista.getArtistaId().equals(id));
    }

    //con un ciclo se busca al artista por el nombre para cambiarle los datos
    public Artista actualizarArtista(Long id, Artista nuevoArtista) {
        for(Artista artista : artistas) {
            if(artista.getArtistaId().equals(id)) {
                artista.setNombre(nuevoArtista.getNombre());
                artista.setGeneroPrincipal(nuevoArtista.getGeneroPrincipal());
                artista.setSolista(nuevoArtista.getSolista());
                return artista;
            }
        }
        return null;
    }

}
