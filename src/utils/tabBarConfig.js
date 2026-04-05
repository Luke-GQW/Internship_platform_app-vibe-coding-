// src/utils/tabBarConfig.js

/**
 * 各角色的 tabBar 配置
 */
export const tabBarConfigs = {
  // 学生角色
  student: {
    list: [
      {
        pagePath: 'pages/student/internship',
        text: '实习',
        iconPath: '/static/c1.png',
        selectedIconPath: '/static/c1.png'
      },
      {
        pagePath: 'pages/student/material',
        text: '材料',
        iconPath: '/static/c2.png',
        selectedIconPath: '/static/c2.png'
      },
      {
        pagePath: 'pages/student/dailylog',
        text: '日志',
        iconPath: '/static/c3.png',
        selectedIconPath: '/static/c3.png'
      },
      {
        pagePath: 'pages/student/weeklyreport',
        text: '周报',
        iconPath: '/static/c4.png',
        selectedIconPath: '/static/c4.png'
      },
      {
        pagePath: 'pages/student/feedback',
        text: '反馈',
        iconPath: '/static/c5.png',
        selectedIconPath: '/static/c5.png'
      },
      {
        pagePath: 'pages/student/score',
        text: '成绩',
        iconPath: '/static/c6.png',
        selectedIconPath: '/static/c6.png'
      },
      {
        pagePath: 'pages/student/profile',
        text: '我的',
        iconPath: '/static/c7.png',
        selectedIconPath: '/static/c7.png'
      }
    ]
  },
  
  // 教师角色
  teacher: {
    list: [
      {
        pagePath: 'pages/teacher/dashboard',
        text: '工作台',
        iconPath: '/static/c1.png',
        selectedIconPath: '/static/c1.png'
      },
      {
        pagePath: 'pages/teacher/studentlist',
        text: '学生',
        iconPath: '/static/c3.png',
        selectedIconPath: '/static/c3.png'
      },
      {
        pagePath: 'pages/teacher/review',
        text: '审核',
        iconPath: '/static/c4.png',
        selectedIconPath: '/static/c4.png'
      },
      {
        pagePath: 'pages/teacher/assessment',
        text: '评定',
        iconPath: '/static/c5.png',
        selectedIconPath: '/static/c5.png'
      }
    ]
  },
  
  // 企业角色
  enterprise: {
    list: [
      {
        pagePath: 'pages/enterprise/profile',
        text: '企业',
        iconPath: '/static/c1.png',
        selectedIconPath: '/static/c1.png'
      },
      {
        pagePath: 'pages/enterprise/joblist',
        text: '岗位',
        iconPath: '/static/c2.png',
        selectedIconPath: '/static/c2.png'
      },
      {
        pagePath: 'pages/enterprise/applicationlist',
        text: '申请',
        iconPath: '/static/c3.png',
        selectedIconPath: '/static/c3.png'
      },
      {
        pagePath: 'pages/enterprise/mentorlist',
        text: '导师',
        iconPath: '/static/c4.png',
        selectedIconPath: '/static/c4.png'
      },
      {
        pagePath: 'pages/enterprise/studentlist',
        text: '学生',
        iconPath: '/static/c5.png',
        selectedIconPath: '/static/c5.png'
      },
      {
        pagePath: 'pages/enterprise/evaluation',
        text: '评价',
        iconPath: '/static/c6.png',
        selectedIconPath: '/static/c6.png'
      }
    ]
  }
}

/**
 * 动态设置 tabBar
 * @param {string} role - 用户角色：student, teacher, enterprise
 */
export function setDynamicTabBar(role) {
  const config = tabBarConfigs[role]
  if (!config) {
    console.error('未找到角色配置:', role)
    return
  }
  
  // 隐藏原有 tabBar
  uni.hideTabBar()
  
  // 设置新的 tabBar
  uni.setTabBarStyle({
    color: config.color || '#7A7E83',
    selectedColor: config.selectedColor || '#2c3e50',
    backgroundColor: config.backgroundColor || '#ffffff',
    borderStyle: config.borderStyle || 'black'
  })
  
  // 添加 tabBar 项（需要逐个添加）
  config.list.forEach((item, index) => {
    if (index === 0) {
      // 第一个页面作为主页
      uni.reLaunch({
        url: `/${item.pagePath}`
      })
    }
  })
}

/**
 * 获取角色的主页路径
 */
export function getHomePagePath(role) {
  const homePages = {
    student: '/pages/student/internship',
    teacher: '/pages/teacher/dashboard',
    enterprise: '/pages/enterprise/profile'
  }
  return homePages[role] || '/pages/common/login'
}
