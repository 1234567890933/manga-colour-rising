.class public Lc/d/e/a0/z/o$x;
.super Lc/d/e/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/e/a0/z/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/e/x<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/e/x;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/e/c0/a;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lc/d/e/c0/a;->x()Lc/d/e/c0/b;

    move-result-object v0

    sget-object v1, Lc/d/e/c0/b;->j:Lc/d/e/c0/b;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Lc/d/e/c0/a;->t()V

    const/4 p1, 0x0

    goto :goto_1

    :cond_0
    sget-object v1, Lc/d/e/c0/b;->g:Lc/d/e/c0/b;

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, Lc/d/e/c0/a;->v()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lc/d/e/c0/a;->n()Z

    move-result p1

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method public b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/lang/Boolean;

    .line 1
    invoke-virtual {p1, p2}, Lc/d/e/c0/c;->q(Ljava/lang/Boolean;)Lc/d/e/c0/c;

    return-void
.end method
