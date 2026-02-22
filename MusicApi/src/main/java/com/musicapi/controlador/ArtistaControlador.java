package com.musicapi.controlador;

import com.musicapi.model.Artista;
import com.musicapi.servicio.ArtistaServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/artistas")
public class ArtistaControlador {

    private final ArtistaServicio artistaServicio;

    public ArtistaControlador(ArtistaServicio artistaServicio) {
        this.artistaServicio = artistaServicio;
    }

    //obtener
    @GetMapping
    public ResponseEntity<List<Artista>> getArtistas() {
        return new ResponseEntity<>(artistaServicio.buscarTodos(), HttpStatus.OK);
    }

    //obtener especifico
    @GetMapping("{artistaId}")
    public ResponseEntity<Artista> getArtista(@PathVariable Long artistaId) {
        Artista artista = artistaServicio.getArtista(artistaId);
        if (artista == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(artista, HttpStatus.OK);
    }


    //publicar o anadir
    @PostMapping
    public ResponseEntity<Artista> postArtista(@RequestBody Artista artista) {
        return new ResponseEntity<>(artistaServicio.postArtista(artista), HttpStatus.CREATED);
    }

    //eliminar
    @DeleteMapping("{artistaId}")
    public ResponseEntity<String> deleteArtista(@PathVariable Long artistaId) {
        boolean eliminado = artistaServicio.deleteArtista(artistaId);
        if (!eliminado) return new ResponseEntity<>("No se encontró al artista", HttpStatus.NOT_FOUND);
        return new ResponseEntity<>("Se elimino al artista", HttpStatus.NO_CONTENT);
    }

    //actualizar
    @PutMapping("{artistaId}")
    public ResponseEntity<Artista> actualizarArtista(@PathVariable Long artistaId, @RequestBody Artista artista) {
        Artista actualizado = artistaServicio.actualizarArtista(artistaId, artista);
        if (actualizado == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }

}
