.class public final Lc/d/b/a/b/i/y;
.super Lc/d/b/a/b/i/l;
.source ""


# instance fields
.field public final synthetic g:Lc/d/b/a/b/i/b;


# direct methods
.method public constructor <init>(Lc/d/b/a/b/i/b;I)V
    .locals 1

    iput-object p1, p0, Lc/d/b/a/b/i/y;->g:Lc/d/b/a/b/i/b;

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lc/d/b/a/b/i/l;-><init>(Lc/d/b/a/b/i/b;ILandroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method public final d()Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/b/i/y;->g:Lc/d/b/a/b/i/b;

    iget-object v0, v0, Lc/d/b/a/b/i/b;->i:Lc/d/b/a/b/i/b$c;

    sget-object v1, Lc/d/b/a/b/b;->f:Lc/d/b/a/b/b;

    check-cast v0, Lc/d/b/a/b/i/b$d;

    invoke-virtual {v0, v1}, Lc/d/b/a/b/i/b$d;->a(Lc/d/b/a/b/b;)V

    const/4 v0, 0x1

    return v0
.end method

.method public final e(Lc/d/b/a/b/b;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/b/i/y;->g:Lc/d/b/a/b/i/b;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/d/b/a/b/i/y;->g:Lc/d/b/a/b/i/b;

    iget-object v0, v0, Lc/d/b/a/b/i/b;->i:Lc/d/b/a/b/i/b$c;

    check-cast v0, Lc/d/b/a/b/i/b$d;

    invoke-virtual {v0, p1}, Lc/d/b/a/b/i/b$d;->a(Lc/d/b/a/b/b;)V

    iget-object p1, p0, Lc/d/b/a/b/i/y;->g:Lc/d/b/a/b/i/b;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    return-void
.end method
