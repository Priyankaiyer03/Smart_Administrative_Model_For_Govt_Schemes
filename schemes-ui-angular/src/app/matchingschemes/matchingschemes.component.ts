import { Component, OnInit } from '@angular/core';
import { NgToastService } from 'ng-angular-popup';
import { Scheme } from '../scheme';
import { SchemeService } from '../scheme.service';
import { ViewChild, ElementRef } from '@angular/core';

@Component({
  selector: 'app-matchingschemes',
  templateUrl: './matchingschemes.component.html',
  styleUrls: ['./matchingschemes.component.css'],
})
export class MatchingschemesComponent implements OnInit {
  searchtext: string = '';
  myschemelist: any = [];
  model: any = {};
  statusmsg: string = '';
  flag: boolean = true;
  hide: boolean = false;
  show: boolean = false;
  noscheme: boolean = false;

  @ViewChild('mySection')
  mySection!: ElementRef;

  constructor(
    private schemeservice: SchemeService,
    private toast: NgToastService
  ) {}

  ngOnInit(): void {
    this.GetMyScheme();
  }

  GetMyScheme() {
    this.schemeservice.GetMyScheme(sessionStorage.getItem('userid'))
    .subscribe({
      next: (data) => {
        debugger;
        this.myschemelist = data as any[];
        console.log(data);

        if (this.myschemelist.length == 0) {
          this.noscheme = true;
        }
      },
      error: (err) => {
        console.log(err);
        this.noscheme = true;
      },
    });
  }
  Apply(schemeid) {
    debugger;
    if (confirm('Are you sure?')) {
      this.schemeservice
        .Apply(sessionStorage.getItem('userid'), schemeid)
        .subscribe({
          next: (data) => {
            alert('Your Application Number is: ' + data.id), " Upload documnets in my application section";
            this.ClearAll();
          },
          error: (err) => {
            alert(err.error)
            console.log(err);
          }
        });
    }
  }

  ShowData(slist: Scheme) {
    this.hide = !this.hide;
    this.model = Object.assign({}, slist);
    setTimeout(() => {
      this.mySection.nativeElement.scrollIntoView({
        behavior: 'smooth',
        block: 'start',
      });
    }, 100);
  }

  SubmitQuery() {
    debugger;
    if (confirm('Are you sure?')) {
      this.model.memberid = sessionStorage.getItem('userid');
      this.schemeservice.AddQuery(this.model).subscribe({
        next: (data) => {
            alert("Query id : "+data.id);
          this.ClearAll();
        },
        error:(err)=>{
          alert(err.error? err.error : "Somthing went wrong");
        }
      });
    }
  }
  ClearAll() {
    this.model.usertype = null;
    this.model.usertypeid = null;
    this.model.age = null;
    this.model.schemetype = null;
    this.model.schemetitle = null;
    this.model.schemedesc = null;
    this.model.docs = null;
    this.model.caste = null;
    this.model.maritialstatus = null;
    this.model.schemeid = null;
    this.model.query = null;
  }

  public expiredscheme(section: string) {
    this.show = !this.show;
    window.location.hash = '';
    window.location.hash = section;
  }
}
