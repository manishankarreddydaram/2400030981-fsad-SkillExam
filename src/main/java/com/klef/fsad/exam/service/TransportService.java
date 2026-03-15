package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportService 
{
    @Autowired
    private TransportRepository transportRepository;

    public String addTransport(Transport transport)
    {
        if (transport.getTransportId() == null)
        {
            return "Transport ID cannot be null";
        }

        transportRepository.save(transport);
        return "Transport Added Successfully";
    }

    public String deleteTransport(int id)
    {
        if (transportRepository.existsById(id))
        {
            transportRepository.deleteById(id);
            return "Transport Deleted Successfully";
        }
        else
        {
            return "Transport ID Not Found";
        }
    }
}