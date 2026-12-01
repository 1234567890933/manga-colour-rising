.class public final Lb/a0/o;
.super Lb/a0/v;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/o$a;
    }
.end annotation


# direct methods
.method public constructor <init>(Lb/a0/o$a;)V
    .locals 2

    iget-object v0, p1, Lb/a0/v$a;->a:Ljava/util/UUID;

    iget-object v1, p1, Lb/a0/v$a;->b:Lb/a0/y/s/p;

    iget-object p1, p1, Lb/a0/v$a;->c:Ljava/util/Set;

    invoke-direct {p0, v0, v1, p1}, Lb/a0/v;-><init>(Ljava/util/UUID;Lb/a0/y/s/p;Ljava/util/Set;)V

    return-void
.end method
