.class public Lb/a0/y/t/a;
.super Lb/a0/y/t/d;
.source ""


# instance fields
.field public final synthetic c:Lb/a0/y/l;

.field public final synthetic d:Ljava/util/UUID;


# direct methods
.method public constructor <init>(Lb/a0/y/l;Ljava/util/UUID;)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/t/a;->c:Lb/a0/y/l;

    iput-object p2, p0, Lb/a0/y/t/a;->d:Ljava/util/UUID;

    invoke-direct {p0}, Lb/a0/y/t/d;-><init>()V

    return-void
.end method


# virtual methods
.method public c()V
    .locals 3

    iget-object v0, p0, Lb/a0/y/t/a;->c:Lb/a0/y/l;

    .line 1
    iget-object v0, v0, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    invoke-virtual {v0}, Lb/s/f;->c()V

    :try_start_0
    iget-object v1, p0, Lb/a0/y/t/a;->c:Lb/a0/y/l;

    iget-object v2, p0, Lb/a0/y/t/a;->d:Ljava/util/UUID;

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v1, v2}, Lb/a0/y/t/d;->a(Lb/a0/y/l;Ljava/lang/String;)V

    invoke-virtual {v0}, Lb/s/f;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lb/s/f;->g()V

    iget-object v0, p0, Lb/a0/y/t/a;->c:Lb/a0/y/l;

    invoke-virtual {p0, v0}, Lb/a0/y/t/d;->b(Lb/a0/y/l;)V

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Lb/s/f;->g()V

    throw v1
.end method
