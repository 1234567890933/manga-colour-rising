.class public Le/a/a/k$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/k;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/k;


# direct methods
.method public constructor <init>(Le/a/a/k;)V
    .locals 0

    iput-object p1, p0, Le/a/a/k$c;->b:Le/a/a/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Le/a/a/k$c;->b:Le/a/a/k;

    iget-object p1, p1, Le/a/a/k;->b:Le/a/a/j;

    .line 1
    sget v0, Le/a/a/j;->s0:I

    invoke-virtual {p1}, Le/a/a/j;->B0()V

    return-void
.end method
