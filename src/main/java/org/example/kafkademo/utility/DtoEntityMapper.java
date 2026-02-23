package org.example.kafkademo.utility;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DtoEntityMapper {
    private final ModelMapper modelMapper;

    @Autowired
    public DtoEntityMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Object convertModel(Object sourceModel, Object destinationModel){
        return this.modelMapper.map(sourceModel, destinationModel.getClass());
    }
}
