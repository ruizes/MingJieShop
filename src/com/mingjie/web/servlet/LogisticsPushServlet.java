package com.mingjie.web.servlet;

import com.mingjie.domain.LogisticsPush;
import com.mingjie.service.LogisticsPushService;
import com.mingjie.service.impl.LogisticsPushServiceImpl;
import com.mingjie.utils.CommonsUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@WebServlet("/logisticsPush")
public class LogisticsPushServlet extends BaseServlet {

    private LogisticsPushService logisticsPushService = new LogisticsPushServiceImpl();

    public void addLogisticsPush(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String lid = request.getParameter("lid");
        String uid = request.getParameter("uid");
        String pushStatus = request.getParameter("pushStatus");

        LogisticsPush logisticsPush = new LogisticsPush();
        logisticsPush.setPid(CommonsUtils.getUUID());
        logisticsPush.setLid(lid);
        logisticsPush.setUid(uid);
        logisticsPush.setPushStatus(pushStatus);
        logisticsPush.setPushTime(new Date());

        logisticsPushService.addLogisticsPush(logisticsPush);

        response.sendRedirect(request.getContextPath() + "/admin/order/list.jsp");
    }

    public void updateLogisticsPush(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pid = request.getParameter("pid");
        String pushStatus = request.getParameter("pushStatus");

        LogisticsPush logisticsPush = logisticsPushService.getLogisticsPushById(pid);
        logisticsPush.setPushStatus(pushStatus);
        logisticsPush.setPushTime(new Date());

        logisticsPushService.updateLogisticsPush(logisticsPush);

        response.sendRedirect(request.getContextPath() + "/admin/order/list.jsp");
    }
}