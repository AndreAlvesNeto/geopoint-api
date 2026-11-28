package br.edu.atitus.geopoint.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.edu.atitus.geopoint.dtos.PointRequest;
import br.edu.atitus.geopoint.entities.Point;
import br.edu.atitus.geopoint.exceptions.BadRequestException;
import br.edu.atitus.geopoint.exceptions.NotFoundException;
import br.edu.atitus.geopoint.repositories.PointRepository;

@Service
public class PointService {

    private final PointRepository pointRepository;

    public PointService(PointRepository pointRepository) {
        this.pointRepository = pointRepository;
    }

    
    private void validar(PointRequest pointRequest) {
        if (pointRequest == null)
            throw new BadRequestException("Objeto nulo");

        if (pointRequest.name() == null || pointRequest.name().isBlank())
            throw new BadRequestException("Nome é obrigatório e não pode conter apenas espaços");

        if (pointRequest.latitude() == null)
            throw new BadRequestException("Latitude é obrigatória");

        if (pointRequest.latitude().compareTo(BigDecimal.valueOf(-90)) < 0
                || pointRequest.latitude().compareTo(BigDecimal.valueOf(90)) > 0)
            throw new BadRequestException("Latitude inválida - Intervalo aceito: -90 a 90");

        if (pointRequest.longitude() == null)
            throw new BadRequestException("Longitude é obrigatória");

        if (pointRequest.longitude().compareTo(BigDecimal.valueOf(-180)) < 0
                || pointRequest.longitude().compareTo(BigDecimal.valueOf(180)) > 0)
            throw new BadRequestException("Longitude inválida - Intervalo aceito: -180 a 180");
    }

    

    private void formatar(Point point) {
        point.setName(point.getName().trim());
        if (point.getDescription() != null)
            point.setDescription(point.getDescription().trim());
    }

    public Point insert(PointRequest pointRequest) {
        validar(pointRequest);

       
        Point point = new Point();
        point.setId(UUID.randomUUID());
        point.setName(pointRequest.name());
        point.setDescription(pointRequest.description());
        point.setLatitude(pointRequest.latitude());
        point.setLongitude(pointRequest.longitude());

        formatar(point);

        if (pointRepository.existsByName(point.getName()))
            throw new BadRequestException("Já existe um ponto com o nome '" + point.getName() + "'");

        pointRepository.save(point);
        return point;
    }

    public List<Point> findAll() {
        return pointRepository.findAll();
    }

    public Point findById(UUID id) {
        Point point = pointRepository.findById(id);
        if (point == null)
            throw new NotFoundException("Ponto não localizado");
        return point;
    }

    public Point update(UUID id, PointRequest pointRequest) {
        
        Point point = findById(id);

        validar(pointRequest);

        point.setName(pointRequest.name());
        point.setDescription(pointRequest.description());
        point.setLatitude(pointRequest.latitude());
        point.setLongitude(pointRequest.longitude());

        formatar(point);

        
        if (pointRepository.existsByNameAndIdNot(point.getName(), id))
            throw new BadRequestException("Já existe outro ponto com o nome '" + point.getName() + "'");

        pointRepository.update(point);
        return point;
    }

    public void delete(UUID id) {
        
        findById(id);
        pointRepository.deleteById(id);
    }
}