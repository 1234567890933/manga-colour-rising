.class public final Lc/d/b/a/e/a/rm1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Landroid/webkit/WebView;

.field public final synthetic c:Lc/d/b/a/e/a/sm1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/sm1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/rm1;->c:Lc/d/b/a/e/a/sm1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/sm1;->d:Landroid/webkit/WebView;

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/rm1;->b:Landroid/webkit/WebView;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/rm1;->b:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    return-void
.end method
