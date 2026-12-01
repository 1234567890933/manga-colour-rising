.class public final synthetic Lc/d/b/a/e/a/kb;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ha;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lb;Lc/d/b/a/e/a/ha;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/kb;->b:Lc/d/b/a/e/a/ha;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/kb;->b:Lc/d/b/a/e/a/ha;

    sget-object v1, Lc/d/b/a/e/a/e8;->p:Lc/d/b/a/e/a/s8;

    const-string v2, "/result"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/ob;->x0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-interface {v0}, Lc/d/b/a/e/a/ha;->i()V

    return-void
.end method
