.class public Lb/u/a/f/f;
.super Lb/u/a/f/e;
.source ""

# interfaces
.implements Lb/u/a/d;


# instance fields
.field public final c:Landroid/database/sqlite/SQLiteStatement;


# direct methods
.method public constructor <init>(Landroid/database/sqlite/SQLiteStatement;)V
    .locals 0

    invoke-direct {p0, p1}, Lb/u/a/f/e;-><init>(Landroid/database/sqlite/SQLiteProgram;)V

    iput-object p1, p0, Lb/u/a/f/f;->c:Landroid/database/sqlite/SQLiteStatement;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lb/u/a/f/f;->c:Landroid/database/sqlite/SQLiteStatement;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    move-result v0

    return v0
.end method
