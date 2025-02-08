import React from 'react'
import ApplicationForm from './ApplicationForm';
import HomeContent from './HomeContent';
import { useField } from './context/FieldList';

const Content = () => {
  //var [initialLoad, setInitialLoad] = useState(0);
  // var signUpFields = [{label : "Name", type : "text", id : "Name", isEditable : true, showLabel : true},{label : "Email", type : "email", id : "Email", isEditable : true, showLabel : true},{label : "PhoneNo", type : "tel", id : "PhoneNo", isEditable : true, showLabel : true},{label : "Date Of Birth", type : "date", id : "DateOfBirth", isEditable : true, showLabel : true},{label : "Password", type : "password", id : "Password", isEditable : true, showLabel : true},{label : "Confirm Password", type : "password", id : "ConfirmPassword", isEditable : true, showLabel : true}];
  // var signInFields = [{label : "UserName", type : "email", placeHolder : "Enter Your Email", id : "UserName", isEditable : true, showLabel : true},{label : "Password", type : "password", id : "Password", isEditable : true, showLabel : true}]
  
  const {signInFields,signUpFields,fieldList,initialLoad,setInitialLoad,actionState} = useField();
  
  
  return (
    <div>
      {/* {initialLoad <=0 && signUpPage()} */}
      {/* <ApplicationForm applicantType = 'newUser' title = 'ABC Pvt. Ltd. WELCOMES YOU' fieldsList = {inputFields}/> */}
      {/* {actionState === "editProfile" ? <ApplicationForm applicantType = 'newUser' title = 'KVR Associates Welcomes You' fieldsList = {fieldList} setInitialLoad = {setInitialLoad}/> : 
      initialLoad === 2 ? <HomeContent/> :
      initialLoad === 0 ? <ApplicationForm applicantType = 'existingUser' title = 'KVR Associates Welcomes You' fieldsList = {signInFields} setInitialLoad = {setInitialLoad}/> : 
      <ApplicationForm applicantType = 'newUser' title = 'KVR Associates Welcomes You' fieldsList = {signUpFields} setInitialLoad = {setInitialLoad}/>} */}

      {actionState === "editProfile" ? <ApplicationForm applicantType = 'newUser' title = 'KVR Associates Welcomes You' fieldsList = {fieldList} setInitialLoad = {setInitialLoad}/> : <HomeContent/> }



    </div>
  )
}

export default Content
