package com.nammaraste.reporter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a@\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e\u00a2\u0006\u0002\b\u0010\u00a2\u0006\u0002\b\u0011H\u0003\u001a2\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u000eH\u0003\u001a4\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003\u001aR\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u000e2\b\b\u0002\u0010 \u001a\u00020!H\u0003\u001a\u0018\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0003\u001a\u001a\u0010%\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010\'H\u0003\u001a4\u0010(\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u001c2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003\u001a\u0010\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020.H\u0003\u001a\u0012\u0010/\u001a\u00020\b2\b\b\u0002\u00100\u001a\u00020\u001cH\u0003\u001a:\u00101\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u00102\u001a\u000203H\u0003\u001a0\u00104\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\b\u0002\u0010)\u001a\u00020!H\u0003\u001aN\u00105\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00106\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u000e2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u00102\u001a\u000203H\u0003\u001a$\u00107\u001a\u00020\b2\u0006\u0010-\u001a\u00020.2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u000eH\u0003\u001aJ\u00108\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u000e2\b\b\u0002\u0010)\u001a\u00020!H\u0003\u001a&\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003\u001a4\u0010=\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u001c2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003\u001a3\u0010>\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u001c\u0010?\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0@\u0012\u0006\u0012\u0004\u0018\u00010A0\u000eH\u0003\u00a2\u0006\u0002\u0010B\u001a2\u0010C\u001a\u00020\b2\u0006\u0010#\u001a\u00020\n2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00012\u0006\u0010G\u001a\u00020HH\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\bI\u0010J\u001a\u0010\u0010K\u001a\u00020\u00142\u0006\u0010L\u001a\u00020MH\u0002\u001a\u0015\u0010N\u001a\u00020\u00012\u0006\u0010O\u001a\u00020\nH\u0002\u00a2\u0006\u0002\u0010P\u001a\b\u0010\u0017\u001a\u00020\nH\u0002\u001a\u001a\u0010Q\u001a\u0004\u0018\u00010\n2\u0006\u0010R\u001a\u00020\n2\u0006\u0010S\u001a\u00020\nH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006T"}, d2 = {"Blue", "Landroidx/compose/ui/graphics/Color;", "J", "Green", "Orange", "Red", "Soft", "AuthScaffold", "", "title", "", "back", "Lkotlin/Function0;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "CameraScreen", "t", "Lcom/nammaraste/reporter/Copy;", "done", "ConfirmationScreen", "ticketId", "view", "home", "HomeScreen", "authVm", "Lcom/nammaraste/reporter/AuthViewModel;", "newReport", "all", "detail", "reportVm", "Lcom/nammaraste/reporter/ReportViewModel;", "Info", "label", "value", "LocationCard", "location", "Lcom/nammaraste/reporter/LocationData;", "LoginScreen", "vm", "toSignUp", "onDone", "MapPreview", "report", "Lcom/nammaraste/reporter/Report;", "NammaRasteApp", "authViewModel", "ProfileScreen", "locationVm", "Lcom/nammaraste/reporter/LocationViewModel;", "ReportDetailScreen", "ReportFormScreen", "imagePath", "ReportRow", "ReportsScreen", "add", "SectionHeader", "action", "click", "SignUpScreen", "SplashScreen", "decide", "Lkotlin/coroutines/Continuation;", "", "(Lcom/nammaraste/reporter/Copy;Lkotlin/jvm/functions/Function1;)V", "StatCard", "count", "", "color", "modifier", "Landroidx/compose/ui/Modifier;", "StatCard-9LQNqLg", "(Ljava/lang/String;IJLandroidx/compose/ui/Modifier;)V", "copy", "kn", "", "statusColor", "status", "(Ljava/lang/String;)J", "validateAuth", "email", "password", "app_debug"})
public final class MainActivityKt {
    private static final long Blue = 0L;
    private static final long Orange = 0L;
    private static final long Green = 0L;
    private static final long Red = 0L;
    private static final long Soft = 0L;
    
    private static final com.nammaraste.reporter.Copy copy(boolean kn) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    private static final void NammaRasteApp(com.nammaraste.reporter.AuthViewModel authViewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SplashScreen(com.nammaraste.reporter.Copy t, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> decide) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void LoginScreen(com.nammaraste.reporter.Copy t, com.nammaraste.reporter.AuthViewModel vm, kotlin.jvm.functions.Function0<kotlin.Unit> toSignUp, kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SignUpScreen(com.nammaraste.reporter.Copy t, com.nammaraste.reporter.AuthViewModel vm, kotlin.jvm.functions.Function0<kotlin.Unit> back, kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AuthScaffold(java.lang.String title, kotlin.jvm.functions.Function0<kotlin.Unit> back, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.ColumnScope, kotlin.Unit> content) {
    }
    
    private static final java.lang.String validateAuth(java.lang.String email, java.lang.String password) {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void HomeScreen(com.nammaraste.reporter.Copy t, com.nammaraste.reporter.AuthViewModel authVm, kotlin.jvm.functions.Function0<kotlin.Unit> newReport, kotlin.jvm.functions.Function0<kotlin.Unit> all, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> detail, com.nammaraste.reporter.ReportViewModel reportVm) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ProfileScreen(com.nammaraste.reporter.Copy t, kotlin.jvm.functions.Function0<kotlin.Unit> back, com.nammaraste.reporter.AuthViewModel authVm, com.nammaraste.reporter.ReportViewModel reportVm, com.nammaraste.reporter.LocationViewModel locationVm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SectionHeader(java.lang.String title, java.lang.String action, kotlin.jvm.functions.Function0<kotlin.Unit> click) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CameraScreen(com.nammaraste.reporter.Copy t, kotlin.jvm.functions.Function0<kotlin.Unit> back, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> done) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ReportFormScreen(com.nammaraste.reporter.Copy t, java.lang.String imagePath, kotlin.jvm.functions.Function0<kotlin.Unit> back, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> done, com.nammaraste.reporter.ReportViewModel reportVm, com.nammaraste.reporter.LocationViewModel locationVm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void LocationCard(com.nammaraste.reporter.Copy t, com.nammaraste.reporter.LocationData location) {
    }
    
    private static final java.lang.String ticketId() {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ConfirmationScreen(com.nammaraste.reporter.Copy t, java.lang.String ticketId, kotlin.jvm.functions.Function0<kotlin.Unit> view, kotlin.jvm.functions.Function0<kotlin.Unit> home) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ReportsScreen(com.nammaraste.reporter.Copy t, kotlin.jvm.functions.Function0<kotlin.Unit> back, kotlin.jvm.functions.Function0<kotlin.Unit> add, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> detail, com.nammaraste.reporter.ReportViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ReportRow(com.nammaraste.reporter.Report report, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> detail) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ReportDetailScreen(com.nammaraste.reporter.Copy t, java.lang.String ticketId, kotlin.jvm.functions.Function0<kotlin.Unit> back, com.nammaraste.reporter.ReportViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void Info(java.lang.String label, java.lang.String value) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MapPreview(com.nammaraste.reporter.Report report) {
    }
    
    private static final long statusColor(java.lang.String status) {
        return 0L;
    }
}