import { Component } from '@angular/core';
import { Patient } from '../../models/Patient';

@Component({
  selector: 'app-patientcreate',
  templateUrl: './patientcreate.component.html',
  styleUrls: ['./patientcreate.component.scss']
})
export class PatientcreateComponent {

  patient: Patient;

  successMessage: string = '';
  errorMessage: string = '';

  constructor() {
    this.patient = new Patient(
      0,
      '',
      new Date(),
      '',
      '',
      ''
    );
  }

  isFormValid(): boolean {

    if (this.patient.patientId <= 0) {
      return false;
    }

    if (this.patient.fullName.trim() === '') {
      return false;
    }

    if (!this.patient.dateOfBirth ||
        isNaN(new Date(this.patient.dateOfBirth).getTime())) {
      return false;
    }

    if (this.patient.contactNumber.trim() === '') {
      return false;
    }

    if (this.patient.email.trim() === '') {
      return false;
    }

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailPattern.test(this.patient.email)) {
      return false;
    }

    if (this.patient.address.trim() === '') {
      return false;
    }

    return true;
  }

  onSubmit(): void {

    this.successMessage = '';
    this.errorMessage = '';

    if (this.isFormValid()) {

      this.successMessage = 'Patient created successfully';

      console.log('Patient details:', this.patient);

    } else {

      this.errorMessage = 'Please enter valid patient details';
    }
  }

  resetForm(): void {

    this.patient = new Patient(
      0,
      '',
      new Date(),
      '',
      '',
      ''
    );

    this.successMessage = '';
    this.errorMessage = '';
  }
}