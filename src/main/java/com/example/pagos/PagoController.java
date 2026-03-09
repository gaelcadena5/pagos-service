package com.example.pagos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoRepository repository;

    @PostMapping("/procesar")
    public Pago procesar(@RequestBody Pago pago) {
        pago.setEstado("COMPLETADO");
        return repository.save(pago);
    }

    @GetMapping("/{id}")
    public Pago getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    @GetMapping("/orden/{id}")
    public List<Pago> getByOrden(@PathVariable String id) {
        return repository.findByOrdenId(id);
    }

    @PutMapping("/{id}/reembolso")
    public Pago reembolso(@PathVariable String id) {
        Pago pago = repository.findById(id).orElse(null);
        if (pago != null) {
            pago.setEstado("REEMBOLSADO");
            return repository.save(pago);
        }
        return null;
    }
}
