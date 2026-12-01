.class public Lc/d/e/a0/z/c$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/e/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/e/a0/z/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/e/i;Lc/d/e/b0/a;)Lc/d/e/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/e/i;",
            "Lc/d/e/b0/a<",
            "TT;>;)",
            "Lc/d/e/x<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p1, p2, Lc/d/e/b0/a;->a:Ljava/lang/Class;

    .line 2
    const-class p2, Ljava/util/Date;

    if-ne p1, p2, :cond_0

    new-instance p1, Lc/d/e/a0/z/c;

    invoke-direct {p1}, Lc/d/e/a0/z/c;-><init>()V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method
