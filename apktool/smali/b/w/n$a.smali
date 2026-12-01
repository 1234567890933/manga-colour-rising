.class public Lb/w/n$a;
.super Lb/w/k;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/w/n;->y()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/w/h;


# direct methods
.method public constructor <init>(Lb/w/n;Lb/w/h;)V
    .locals 0

    iput-object p2, p0, Lb/w/n$a;->a:Lb/w/h;

    invoke-direct {p0}, Lb/w/k;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Lb/w/h;)V
    .locals 1

    iget-object v0, p0, Lb/w/n$a;->a:Lb/w/h;

    invoke-virtual {v0}, Lb/w/h;->y()V

    invoke-virtual {p1, p0}, Lb/w/h;->v(Lb/w/h$d;)Lb/w/h;

    return-void
.end method
