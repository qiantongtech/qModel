/*
 * This file is part of qModel.
 *
 * Copyright (c) 2025-present Jiangsu Qiantong Technology Co., Ltd.
 *
 * Use, reproduction, modification, and distribution of this file are
 * subject to the terms of the LICENSE file in the project root directory.
 *
 * For both commercial and non-commercial use, you must comply with the
 * requirements in LICENSE to retain the qModel logo, copyright notices,
 * license notices, and attribution information. Any removal, concealment,
 * obscuring, replacement, or modification of such marks or notices requires
 * a separate commercial license obtained in advance from
 * Jiangsu Qiantong Technology Co., Ltd.
 *
 * When reproducing, modifying, or distributing this file or derivative
 * source code, you must retain this file header notice in its entirety.
 *
 * This notice is a summary of the license terms. The LICENSE file governs
 * the specific rights and obligations.
 *
 * Commercial licensing inquiries: `https://docs.qmodel.tech/business/policy.html`
 */

/* Layout */
import Layout from '@/layout/index.vue';

// 示例模块动公共路由
export default [
    {
        path: '/model',
        component: Layout,
        hidden: true,
        children: [
            {
                path: 'modelManageView',
                component: () => import('@/views/model/modelManage/details/index.vue'),
                name: 'modelManageView',
                meta: {
                    title: '模型详情',
                    noCache: true,
                    activeMenu: '/model/manage',
                    breadcrumbParent: [{ title: '模型中心', path: '/model/manage' }]
                }
            },
            {
                path: 'calc/detail',
                component: () => import('@/views/model/calc/detail/index.vue'),
                name: 'CalcDetail',
                meta: {
                    title: '模型计算详情',
                    noCache: true,
                    activeMenu: '/calc/model/calc',
                    breadcrumbParent: [
                        { title: '模型计算', path: '/calc' },
                        { title: '计算任务', path: '/model/calc' }
                    ]
                }
            },
            {
                path: 'modelManage/add',
                component: () => import('@/views/model/modelManage/add/index.vue'),
                name: 'ModelManageAdd',
                meta: {
                    title: '新增模型',
                    noCache: true,
                    activeMenu: '/model/manage',
                    breadcrumbParent: [{ title: '模型中心', path: '/model/manage' }]
                }
            },
            {
                path: 'modelManage/edit',
                component: () => import('@/views/model/modelManage/add/index.vue'),
                name: 'ModelManageEdit',
                meta: {
                    title: '修改模型',
                    noCache: true,
                    activeMenu: '/model/manage',
                    breadcrumbParent: [{ title: '模型中心', path: '/model/manage' }]
                }
            },
            {
                path: 'modelManageView/modelVersionDiff',
                component: () => import('@/views/model/modelManage/details/modelVersionDiff.vue'),
                name: 'modelVersionDiff',
                meta: {
                    title: '模型版本对比',
                    noCache: true,
                    activeMenu: '/model/modelManage',
                    breadcrumbParent: [{ title: '模型中心', path: '/model/manage' },
                        { title: '模型详情', path: '/model/modelManageView' }]
                }
            },
            {
                path: 'modelManageView/modelVersion/add',
                component: () => import('@/views/model/modelManage/add/index.vue'),
                name: 'modelVersionAdd',
                meta: {
                    title: '新增模型版本',
                    noCache: true,
                    activeMenu: '/model/modelManage',
                    breadcrumbParent: [{ title: '模型中心', path: '/model/manage' },
                        { title: '模型详情', path: '/model/modelManageView' }]
                }
            },
            {
                path: 'modelManageView/modelVersion/edit',
                component: () => import('@/views/model/modelManage/add/index.vue'),
                name: 'modelVersionEdit',
                meta: {
                    title: '修改模型版本',
                    noCache: true,
                    activeMenu: '/model/modelManage',
                    breadcrumbParent: [{ title: '模型中心', path: '/model/manage' },
                        { title: '模型详情', path: '/model/modelManageView' }]
                }
            }
        ]
    },
    // 数据管理 - API 接入（本次迁移新增的隐藏路由）
    {
        path: '/data',
        component: Layout,
        hidden: true,
        children: [
            {
                path: 'api/add',
                component: () => import('@/views/model/modelData/api/add/index.vue'),
                name: 'ModelDataApiAdd',
                meta: {
                    title: '新增API接入',
                    noCache: true,
                    activeMenu: '/data/api'
                }
            },
            {
                path: 'api/edit',
                component: () => import('@/views/model/modelData/api/add/index.vue'),
                name: 'ModelDataApiEdit',
                meta: {
                    title: '修改API接入',
                    noCache: true,
                    activeMenu: '/data/api'
                }
            },
            {
                path: 'api/detail',
                component: () => import('@/views/model/modelData/api/detail/index.vue'),
                name: 'ModelDataApiDetail',
                meta: {
                    title: 'API接入详情',
                    noCache: true,
                    activeMenu: '/data/api'
                }
            }
        ]
    }
];
