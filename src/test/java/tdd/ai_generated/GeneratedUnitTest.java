
package io.github.jpanachida.genai.fortesting.petclinic.service;

import java.util.List;
import io.github.jpanachida.genai.fortesting_pet_clinic.model.Appointment;
import io.github.jpanachida.genai.fortesting_pet_clinic.repository.AppointmentRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class PetClinicCenter {

    private final AppointmentRepository appointmentRepository;

    @Autowired
    public PetClinicCenter(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public void scheduleAppointment(Appointment appointment) {
        appointmentRepository.save(appointment);
    }
}