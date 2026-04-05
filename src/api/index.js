// src/api/index.js
import auth from './modules/auth'
import student from './modules/student'
import teacher from './modules/teacher'
import enterprise from './modules/enterprise'
import common from './modules/common'

export default {
  auth,
  student,
  teacher,
  enterprise,
  common
}