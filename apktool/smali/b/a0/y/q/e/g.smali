.class public Lb/a0/y/q/e/g;
.super Lb/a0/y/q/e/c;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lb/a0/y/q/e/c<",
        "Lb/a0/y/q/b;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V
    .locals 0

    invoke-static {p1, p2}, Lb/a0/y/q/f/g;->a(Landroid/content/Context;Lb/a0/y/t/t/a;)Lb/a0/y/q/f/g;

    move-result-object p1

    .line 1
    iget-object p1, p1, Lb/a0/y/q/f/g;->c:Lb/a0/y/q/f/e;

    .line 2
    invoke-direct {p0, p1}, Lb/a0/y/q/e/c;-><init>(Lb/a0/y/q/f/d;)V

    return-void
.end method


# virtual methods
.method public b(Lb/a0/y/s/p;)Z
    .locals 2

    iget-object p1, p1, Lb/a0/y/s/p;->j:Lb/a0/d;

    .line 1
    iget-object p1, p1, Lb/a0/d;->a:Lb/a0/n;

    .line 2
    sget-object v0, Lb/a0/n;->d:Lb/a0/n;

    if-eq p1, v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    sget-object v0, Lb/a0/n;->g:Lb/a0/n;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public c(Ljava/lang/Object;)Z
    .locals 1

    check-cast p1, Lb/a0/y/q/b;

    .line 1
    iget-boolean v0, p1, Lb/a0/y/q/b;->a:Z

    if-eqz v0, :cond_1

    .line 2
    iget-boolean p1, p1, Lb/a0/y/q/b;->c:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method
