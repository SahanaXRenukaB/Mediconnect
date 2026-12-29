import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { DoctorSampleComponent } from './components/doctorsample/doctorsample.component';
import { PatientSampleComponent } from './components/patientsample/patientsample.component';

const routes: Routes = [
  {
    path: 'doctor/:id',
    component: DoctorSampleComponent
  },
  {
    path: 'patient',
    component: PatientSampleComponent
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class MediConnectRoutingModule {}

// import { NgModule } from "@angular/core";
// import { RouterModule, Routes } from "@angular/router";

// const routes: Routes = [];

// @NgModule({
//   imports: [RouterModule.forChild(routes)],
//   exports: [RouterModule],
// })
// export class MediConnectRoutingModule {}
