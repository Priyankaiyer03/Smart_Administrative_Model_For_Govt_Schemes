import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Scheme } from './scheme';
import { Observable } from 'rxjs';

const baseurl = "http://localhost:8080/api/v1"
@Injectable({
  providedIn: 'root'
})
export class SchemeService {

  constructor(private http:HttpClient) { }

  AdminLogin(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/admin/login',data);
  }

  MemberLogin(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/members/login',data);
  }

  AddTypes(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/user-types',data)
  }

  GetUserType():Observable<Scheme[]>
  {
    return this.http.get<Scheme[]>(baseurl+'/user-types');
  }

  DeleteSchemeType(typeid):Observable<any>
  {
    return this.http.delete(baseurl+`/user-types/${typeid}`,{responseType:'text'});
  }

  AddCaste(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/AddCastes',data)
  }

  GetCaste():Observable<Scheme[]>
  {
    return this.http.get<Scheme[]>(baseurl+'/GetCaste');
  }

  DeleteCaste(casteid):Observable<any>
  {
  return this.http.delete(baseurl+`/DeleteCaste/${casteid}`,{responseType:'text'});
  }
 AddScheme(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/AddScheme',data)
  }

  EditScheme(schemeid, data):Observable<any>
  {
    return this.http.put(baseurl+`/EditScheme/${schemeid}`,data);
  }
  DeleteScheme(schemeid):Observable<any>
  {
    return this.http.delete(baseurl+`/DeleteScheme/${schemeid}`,{responseType:'text'});
  }
  GetAllSchemes():Observable<any>
  {
    return this.http.get<any>(baseurl+'/GetAllSchemes');
  }
  RegisterMember(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/members',data);
  }
  GetMyApplication(memberId):Observable<any[]>
  {
    return this.http.get<any[]>(baseurl+`/members/${memberId}/applications`);
  }
  GetMembers():Observable<Scheme[]>
  {
    return this.http.get<Scheme[]>(baseurl+'/members');
  }
  DeleteMember(memberid):Observable<any>
  {
    return this.http.delete(baseurl+`/members/${memberid}`,{responseType:'text'});
  }
  EditMember(memberid,data):Observable<any>
  {
    return this.http.put(baseurl+`/members/${memberid}`,data,{responseType:'text'});
  }



  



  

  

  
  AddQuery(data:any):Observable<any>
  {
    return this.http.post(baseurl+`/members/${data.memberid}/schemes/${data.id}/queries`,data);
  }
  GetAllMemberQuery(memberId):Observable<any>
  {
    return this.http.get<any>(baseurl+`/members/${memberId}/queries`);
  }
  GetMyScheme(memberid):Observable<any>
  {
    return this.http.get<any>(baseurl+`/schemes/matching/${memberid}`);
  }
  Apply(memberId,schemeId):Observable<any>
  {
    return this.http.post(baseurl+`/members/${memberId}/schemes/${schemeId}/applications`,schemeId);
  }
  GiveReply(queryId,data):Observable<any>
  {
    return this.http.put(baseurl+`/queries/${queryId}`,data,{responseType:'text'});
  }
  GetAllApplication():Observable<any>
  {
    return this.http.get<any>(baseurl+'/applications');
  }
  AppAction(applicationId,data):Observable<any>
  {
    return this.http.put(baseurl+`/applications/${applicationId}`,data, {responseType:'text'});
  }

  GetMemberbyId(memberid:any):Observable<any>
  {
    return this.http.get(baseurl+`/members/${memberid}`);
  }
  

  

  

  


  

  


  

  GetApplicationById(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/GetApplicationById',data);
  }

  

  GetAllQuery():Observable<any>
  {
    return this.http.get<any>(baseurl+'/queries');
  }

  GetQueryById(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/GetApplicationById',data);
  }

  
  

  DeleteQuery(data:any):Observable<any>
  {
    return this.http.post(baseurl+'/DeleteQuery',data);
  }

  DownloadFile(data:any):Observable<any>
{
  return this.http.post(baseurl+'/Download',data);
}

UploadFile(applicationId,formData):Observable<any>
{
  return this.http.put(baseurl+`/UploadFile/${applicationId}`,formData,{responseType:'text'})
}

}


// ,{
//   headers: {
//       'Content-Type': 'multipart/form-data'
//   }
// });