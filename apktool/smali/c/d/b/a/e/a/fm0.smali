.class public final synthetic Lc/d/b/a/e/a/fm0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/xn2;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/fm0;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lp2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/fm0;->a:Ljava/lang/String;

    .line 1
    iget-boolean v1, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v1, 0x0

    iput-boolean v1, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object p1, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/np2;

    invoke-static {p1, v0}, Lc/d/b/a/e/a/np2;->A(Lc/d/b/a/e/a/np2;Ljava/lang/String;)V

    return-void
.end method
