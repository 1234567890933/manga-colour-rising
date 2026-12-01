.class public final Lc/d/b/a/e/a/or1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# instance fields
.field public final b:Lc/d/b/a/e/a/ur1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ur1<",
            "TV;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "+TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/ct1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ur1<",
            "TV;>;",
            "Lc/d/b/a/e/a/ct1<",
            "+TV;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/or1;->b:Lc/d/b/a/e/a/ur1;

    iput-object p2, p0, Lc/d/b/a/e/a/or1;->c:Lc/d/b/a/e/a/ct1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/or1;->b:Lc/d/b/a/e/a/ur1;

    invoke-static {v0}, Lc/d/b/a/e/a/ur1;->o(Lc/d/b/a/e/a/ur1;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, p0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/or1;->c:Lc/d/b/a/e/a/ct1;

    .line 1
    invoke-static {v0}, Lc/d/b/a/e/a/ur1;->f(Lc/d/b/a/e/a/ct1;)Ljava/lang/Object;

    move-result-object v0

    .line 2
    sget-object v1, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    .line 3
    iget-object v2, p0, Lc/d/b/a/e/a/or1;->b:Lc/d/b/a/e/a/ur1;

    invoke-virtual {v1, v2, p0, v0}, Lc/d/b/a/e/a/jr1;->e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/or1;->b:Lc/d/b/a/e/a/ur1;

    .line 4
    invoke-static {v0}, Lc/d/b/a/e/a/ur1;->v(Lc/d/b/a/e/a/ur1;)V

    :cond_1
    return-void
.end method
