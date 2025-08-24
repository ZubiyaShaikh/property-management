package com.mycompany.property_management.service.impl;

import com.mycompany.property_management.DTO.PropertyDTO;
import com.mycompany.property_management.converter.PropertyConverter;
import com.mycompany.property_management.entity.PropertyEntity;
import com.mycompany.property_management.repository.PropertyRepository;
import com.mycompany.property_management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class propertyServiceImpl implements PropertyService {

   @Autowired
    private PropertyRepository propertyRepository;

   @Autowired
   private PropertyConverter propertyConverter;

    @Override
    public PropertyDTO saveProperty(PropertyDTO propertyDTO){

        PropertyEntity pe = propertyConverter.convertDTOtoEntity(propertyDTO);
        pe = propertyRepository.save(pe);

        propertyDTO = propertyConverter.convertEntitytoDTO(pe);

        return propertyDTO;
    }

    @Override
    public List<PropertyDTO> getAllProperties() {
      List<PropertyEntity> listOfProperties =(List<PropertyEntity> ) propertyRepository.findAll();
        List<PropertyDTO> propList = new ArrayList<>();
      for (PropertyEntity pe:listOfProperties) {
          PropertyDTO dto =   propertyConverter.convertEntitytoDTO(pe);
          propList.add(dto);
      }

        return List.of();
    }

    @Override
    public PropertyDTO updateProperty(PropertyDTO propertyDTO, Long propertyId) {

        PropertyDTO dto = null;
       Optional<PropertyEntity> optEn = propertyRepository.findById(propertyId); // optional helps us to do a nice null check
        if(optEn.isPresent())
        {
            PropertyEntity pe = optEn.get();
            pe.setTitle(propertyDTO.getTitle());
            pe.setDescription(propertyDTO.getDescription());
            pe.setOwnerName(propertyDTO.getOwnerName());
            pe.setOwnerEmail(propertyDTO.getOwnerEmail());
            pe.setPrice(propertyDTO.getPrice());
            pe.setAddress(propertyDTO.getAddress());

            dto = propertyConverter.convertEntitytoDTO(pe);
            propertyRepository.save(pe);


        }
        return dto;
    }

    @Override
    public PropertyDTO updatePropertyDescription(PropertyDTO propertyDTO, Long propertyId) {

        PropertyDTO dto = null;
        Optional<PropertyEntity> optEn = propertyRepository.findById(propertyId); // optional helps us to do a nice null check
        if(optEn.isPresent())
        {
            PropertyEntity pe = optEn.get();
            pe.setDescription(propertyDTO.getDescription());
            dto = propertyConverter.convertEntitytoDTO(pe);
            propertyRepository.save(pe);
        }
        return dto;
    }

    @Override
    public void deleteProperty(Long Id) {

        propertyRepository.deleteById(Id);

    }

    ;
}
