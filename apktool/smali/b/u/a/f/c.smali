.class public Lb/u/a/f/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/u/a/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/u/a/f/c$a;
    }
.end annotation


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Ljava/lang/String;

.field public final d:Lb/u/a/c$a;

.field public final e:Z

.field public final f:Ljava/lang/Object;

.field public g:Lb/u/a/f/c$a;

.field public h:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lb/u/a/c$a;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/u/a/f/c;->b:Landroid/content/Context;

    iput-object p2, p0, Lb/u/a/f/c;->c:Ljava/lang/String;

    iput-object p3, p0, Lb/u/a/f/c;->d:Lb/u/a/c$a;

    iput-boolean p4, p0, Lb/u/a/f/c;->e:Z

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/u/a/f/c;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Lb/u/a/f/c$a;
    .locals 6

    iget-object v0, p0, Lb/u/a/f/c;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lb/u/a/f/c;->g:Lb/u/a/f/c$a;

    if-nez v1, :cond_1

    const/4 v1, 0x1

    new-array v1, v1, [Lb/u/a/f/a;

    iget-object v2, p0, Lb/u/a/f/c;->c:Ljava/lang/String;

    if-eqz v2, :cond_0

    iget-boolean v2, p0, Lb/u/a/f/c;->e:Z

    if-eqz v2, :cond_0

    new-instance v2, Ljava/io/File;

    iget-object v3, p0, Lb/u/a/f/c;->b:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    move-result-object v3

    iget-object v4, p0, Lb/u/a/f/c;->c:Ljava/lang/String;

    invoke-direct {v2, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v3, Lb/u/a/f/c$a;

    iget-object v4, p0, Lb/u/a/f/c;->b:Landroid/content/Context;

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    iget-object v5, p0, Lb/u/a/f/c;->d:Lb/u/a/c$a;

    invoke-direct {v3, v4, v2, v1, v5}, Lb/u/a/f/c$a;-><init>(Landroid/content/Context;Ljava/lang/String;[Lb/u/a/f/a;Lb/u/a/c$a;)V

    iput-object v3, p0, Lb/u/a/f/c;->g:Lb/u/a/f/c$a;

    goto :goto_0

    :cond_0
    new-instance v2, Lb/u/a/f/c$a;

    iget-object v3, p0, Lb/u/a/f/c;->b:Landroid/content/Context;

    iget-object v4, p0, Lb/u/a/f/c;->c:Ljava/lang/String;

    iget-object v5, p0, Lb/u/a/f/c;->d:Lb/u/a/c$a;

    invoke-direct {v2, v3, v4, v1, v5}, Lb/u/a/f/c$a;-><init>(Landroid/content/Context;Ljava/lang/String;[Lb/u/a/f/a;Lb/u/a/c$a;)V

    iput-object v2, p0, Lb/u/a/f/c;->g:Lb/u/a/f/c$a;

    :goto_0
    iget-object v1, p0, Lb/u/a/f/c;->g:Lb/u/a/f/c$a;

    iget-boolean v2, p0, Lb/u/a/f/c;->h:Z

    invoke-virtual {v1, v2}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    :cond_1
    iget-object v1, p0, Lb/u/a/f/c;->g:Lb/u/a/f/c$a;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public close()V
    .locals 1

    invoke-virtual {p0}, Lb/u/a/f/c;->a()Lb/u/a/f/c$a;

    move-result-object v0

    invoke-virtual {v0}, Lb/u/a/f/c$a;->close()V

    return-void
.end method

.method public e()Lb/u/a/b;
    .locals 1

    invoke-virtual {p0}, Lb/u/a/f/c;->a()Lb/u/a/f/c$a;

    move-result-object v0

    invoke-virtual {v0}, Lb/u/a/f/c$a;->d()Lb/u/a/b;

    move-result-object v0

    return-object v0
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lb/u/a/f/c;->c:Ljava/lang/String;

    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 2

    iget-object v0, p0, Lb/u/a/f/c;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lb/u/a/f/c;->g:Lb/u/a/f/c$a;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    :cond_0
    iput-boolean p1, p0, Lb/u/a/f/c;->h:Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
