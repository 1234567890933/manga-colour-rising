.class public Lb/a0/y/q/f/g;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static e:Lb/a0/y/q/f/g;


# instance fields
.field public a:Lb/a0/y/q/f/a;

.field public b:Lb/a0/y/q/f/b;

.field public c:Lb/a0/y/q/f/e;

.field public d:Lb/a0/y/q/f/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    new-instance v0, Lb/a0/y/q/f/a;

    invoke-direct {v0, p1, p2}, Lb/a0/y/q/f/a;-><init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V

    iput-object v0, p0, Lb/a0/y/q/f/g;->a:Lb/a0/y/q/f/a;

    new-instance v0, Lb/a0/y/q/f/b;

    invoke-direct {v0, p1, p2}, Lb/a0/y/q/f/b;-><init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V

    iput-object v0, p0, Lb/a0/y/q/f/g;->b:Lb/a0/y/q/f/b;

    new-instance v0, Lb/a0/y/q/f/e;

    invoke-direct {v0, p1, p2}, Lb/a0/y/q/f/e;-><init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V

    iput-object v0, p0, Lb/a0/y/q/f/g;->c:Lb/a0/y/q/f/e;

    new-instance v0, Lb/a0/y/q/f/f;

    invoke-direct {v0, p1, p2}, Lb/a0/y/q/f/f;-><init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V

    iput-object v0, p0, Lb/a0/y/q/f/g;->d:Lb/a0/y/q/f/f;

    return-void
.end method

.method public static declared-synchronized a(Landroid/content/Context;Lb/a0/y/t/t/a;)Lb/a0/y/q/f/g;
    .locals 2

    const-class v0, Lb/a0/y/q/f/g;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lb/a0/y/q/f/g;->e:Lb/a0/y/q/f/g;

    if-nez v1, :cond_0

    new-instance v1, Lb/a0/y/q/f/g;

    invoke-direct {v1, p0, p1}, Lb/a0/y/q/f/g;-><init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V

    sput-object v1, Lb/a0/y/q/f/g;->e:Lb/a0/y/q/f/g;

    :cond_0
    sget-object p0, Lb/a0/y/q/f/g;->e:Lb/a0/y/q/f/g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method
