.class public Lc/d/e/a0/z/o$i;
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
        "Ljava/math/BigInteger;",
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

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v0, Ljava/math/BigInteger;

    invoke-virtual {p1}, Lc/d/e/c0/a;->v()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    move-object p1, v0

    :goto_0
    return-object p1

    :catch_0
    move-exception p1

    new-instance v0, Lc/d/e/v;

    invoke-direct {v0, p1}, Lc/d/e/v;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/math/BigInteger;

    .line 1
    invoke-virtual {p1, p2}, Lc/d/e/c0/c;->r(Ljava/lang/Number;)Lc/d/e/c0/c;

    return-void
.end method
