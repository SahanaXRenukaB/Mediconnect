import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

import { MediConnectRoutingModule } from './mediconnect-routing.module';

import { PatientSampleComponent } from './components/patientsample/patientsample.component';
import { DoctorSampleComponent } from './components/doctorsample/doctorsample.component';

@NgModule({
  declarations: [],

  imports: [
    CommonModule,
    ReactiveFormsModule,
    HttpClientModule,
    MediConnectRoutingModule,
    PatientSampleComponent,
    DoctorSampleComponent
  ],

  exports: [
    PatientSampleComponent,
    DoctorSampleComponent
  ]
})
export class MediconnectModule {}